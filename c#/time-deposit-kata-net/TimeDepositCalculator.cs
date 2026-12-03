using System;
using System.Collections.Generic;
using System.Numerics;

namespace time_deposit_kata_net
{
    public class TimeDepositCalculator
    {
        public void UpdateBalance(List<TimeDeposit> temps, DateOnly asOfDate)
        {
            for (int i = 0; i < temps.Count; i++)
            {
                double interest = 0;
                int age = asOfDate.DayNumber - temps[i].OpenedDate.DayNumber;

                if (age > 30)
                {
                    if (temps[i].PlanType == "student")
                    {
                        if (age < 366)
                        {
                            interest += temps[i].Balance * 0.03 / 12;
                        }
                    }
                    else if (temps[i].PlanType == "premium")
                    {
                        if (age > 45)
                        {
                            interest += temps[i].Balance * 0.05 / 12;
                        }
                    }
                    else if (temps[i].PlanType == "basic")
                    {
                        interest += temps[i].Balance * 0.01 / 12;
                    }
                }

                temps[i].Balance += RoundHalfUpToTwoDecimals(interest);
                if (interest > 0)
                {
                    temps[i].LastInterestAppliedDate = asOfDate;
                }
            }
        }

        // Rounds to 2 decimals the way Java's new BigDecimal(interest).setScale(2, HALF_UP) does:
        // on the exact binary value of the double. Math.Round(double, 2) scales the double and
        // can round a value a hair below a .xx5 midpoint up, so the exact expansion is used.
        private static double RoundHalfUpToTwoDecimals(double value)
        {
            if (value == 0.0)
            {
                return 0.0;
            }

            long bits = BitConverter.DoubleToInt64Bits(value);
            bool negative = bits < 0;
            long magnitude = bits & 0x7FFFFFFFFFFFFFFFL;
            int exponentBits = (int)((magnitude >> 52) & 0x7FF);
            long mantissa = magnitude & 0x000FFFFFFFFFFFFFL;
            if (exponentBits != 0)
            {
                mantissa |= 0x0010000000000000L; // implicit leading 1 (normal number)
            }

            // value = mantissa * 2^shift
            int shift = exponentBits - 1075;
            BigInteger numerator = (BigInteger)mantissa * 100;
            BigInteger scaled; // = round(value * 100), ties away from zero
            if (shift >= 0)
            {
                scaled = numerator << shift;
            }
            else
            {
                BigInteger divisor = BigInteger.One << -shift;
                BigInteger quotient = BigInteger.DivRem(numerator, divisor, out BigInteger remainder);
                if (2 * remainder >= divisor)
                {
                    quotient += 1;
                }
                scaled = quotient;
            }

            double rounded = (double)scaled / 100.0;
            return negative ? -rounded : rounded;
        }
    }
}

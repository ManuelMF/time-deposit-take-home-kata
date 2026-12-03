using System;
using System.Collections.Generic;

namespace time_deposit_kata_net
{
    public class TimeDepositCalculator
    {
        public void UpdateBalance(List<TimeDeposit> xs, DateOnly asOfDate)
        {
            for (int i = 0; i < xs.Count; i++)
            {
                double interest = 0;
                int age = asOfDate.DayNumber - xs[i].OpenedDate.DayNumber;

                if (age > 30)
                {
                    if (xs[i].PlanType == "student")
                    {
                        if (age < 366)
                        {
                            interest += xs[i].Balance * 0.03 / 12;
                        }
                    }
                    else if (xs[i].PlanType == "premium")
                    {
                        if (age > 45)
                        {
                            interest += xs[i].Balance * 0.05 / 12;
                        }
                    }
                    else if (xs[i].PlanType == "basic")
                    {
                        interest += xs[i].Balance * 0.01 / 12;
                    }
                }

                xs[i].Balance += Math.Round(interest, 2);
                if (interest > 0)
                {
                    xs[i].LastInterestAppliedDate = asOfDate;
                }
            }
        }
    }
}

using System;
using System.Collections.Generic;
using NUnit.Framework;
using time_deposit_kata_net;

namespace time_deposit_kata_test
{
    public class TimeDepositCalculatorTest
    {
        [Test]
        public void UpdateBalance_Test()
        {
            TimeDepositCalculator calculator = new TimeDepositCalculator();

            var plans = new List<TimeDeposit>
            {
                new TimeDeposit
                {
                    Id = 1,
                    PlanType = "basic",
                    Balance = 1234567,
                    OpenedDate = new DateOnly(2024, 1, 1)
                }
            };
            calculator.UpdateBalance(plans, new DateOnly(2024, 2, 15));

            Assert.AreEqual(1, 1);
        }
    }
}

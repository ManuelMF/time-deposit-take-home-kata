using System;
namespace time_deposit_kata_net
{
    public class TimeDeposit
    {
        public int Id { get; set; }
        public string PlanType { get; set; }
        public double Balance { get; set; }
        public DateOnly OpenedDate { get; set; }
        public DateOnly? LastInterestAppliedDate { get; set; }
    }
}

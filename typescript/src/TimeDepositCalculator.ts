import { TimeDeposit } from './TimeDeposit'

// Age uses the calendar day of each Date in the runtime's local time zone.
const dayNumber = (date: Date): number => Math.floor(Date.UTC(date.getFullYear(), date.getMonth(), date.getDate()) / 86_400_000)

export class TimeDepositCalculator {
  public updateBalance(xs: TimeDeposit[], asOfDate: Date) {
    for (let i = 0; i < xs.length; i++) {
      let a = 0
      const age = dayNumber(asOfDate) - dayNumber(xs[i].openedDate)

      if (age > 30) {
        if (xs[i].planType === 'student') {
          if (age < 366) {
            a += (xs[i].balance * 0.03) / 12
          }
        } else if (xs[i].planType === 'premium') {
          if (age > 45) {
            a += (xs[i].balance * 0.05) / 12
          }
        } else if (xs[i].planType === 'basic') {
          a += (xs[i].balance * 0.01) / 12
        }
      }

      const a2d = Math.round((a + Number.EPSILON) * 100) / 100

      xs[i].balance += a2d
      if (a > 0) {
        xs[i].lastInterestAppliedDate = new Date(asOfDate.getTime())
      }
    }
  };
}

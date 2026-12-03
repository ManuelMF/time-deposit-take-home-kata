import { TimeDeposit } from './TimeDeposit'

export class TimeDepositCalculator {
  public updateBalance(xs: TimeDeposit[], asOfDate: Date) {
    for (let i = 0; i < xs.length; i++) {
      let a = 0
      const age = Math.floor((asOfDate.getTime() - xs[i].openedDate.getTime()) / 86_400_000)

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

      const a2d = Number(a.toFixed(2))

      xs[i].balance += a2d
      if (a > 0) {
        xs[i].lastInterestAppliedDate = new Date(asOfDate.getTime())
      }
    }
  };
}

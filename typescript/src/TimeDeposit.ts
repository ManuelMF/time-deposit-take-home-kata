export class TimeDeposit {
  public id: number
  public planType: string
  public balance: number
  public openedDate: Date
  public lastInterestAppliedDate: Date | null

  constructor(id: number, planType: string, balance: number, openedDate: Date, lastInterestAppliedDate: Date | null = null) {
    this.id = id
    this.planType = planType;
    this.balance = balance;
    this.openedDate = openedDate
    this.lastInterestAppliedDate = lastInterestAppliedDate
  }
}

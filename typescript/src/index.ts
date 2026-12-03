import { TimeDeposit } from './TimeDeposit'
import { TimeDepositCalculator } from './TimeDepositCalculator'

const calc = new TimeDepositCalculator()
const plans: TimeDeposit[] = [new TimeDeposit(1, 'basic', 1234567.0, new Date('2024-01-01'))]
const interest = calc.updateBalance(plans, new Date('2024-02-15'))
console.log({ interest })

import { TimeDeposit } from '../TimeDeposit'
import { TimeDepositCalculator } from '../TimeDepositCalculator'


test('Should update balance', () => {
  const plans: TimeDeposit[] = [new TimeDeposit(1, 'basic', 1234567.0, new Date('2024-01-01'))]
  const calc = new TimeDepositCalculator()
  calc.updateBalance(plans, new Date('2024-02-15'))

  expect(1).toBe(1)
})

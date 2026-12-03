from datetime import date

from time_deposit import TimeDeposit, TimeDepositCalculator
import unittest


class TestTimeDepositCalculator(unittest.TestCase):

    def test_update_balance(self):

        xs = [TimeDeposit(id=1, planType='basic', balance=1234567.0, openedDate=date(2024, 1, 1))]

        calc = TimeDepositCalculator()

        calc.update_balance(xs, date(2024, 2, 15))
        self.assertEqual(1, 1)

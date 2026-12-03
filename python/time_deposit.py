from decimal import Decimal, ROUND_HALF_UP


class TimeDeposit:
    def __init__(self, id, planType, balance, openedDate, lastInterestAppliedDate=None):
        self.id = id
        self.planType = planType
        self.balance = balance
        self.openedDate = openedDate
        self.lastInterestAppliedDate = lastInterestAppliedDate


class TimeDepositCalculator:

    def update_balance(self, xs, as_of_date):
        for td in xs:
            interest = 0
            age = (as_of_date - td.openedDate).days
            if age > 30:
                if td.planType == 'student':
                    if age < 366:
                        interest += (td.balance * 0.03)/12
                elif td.planType == 'premium':
                    if age > 45:
                        interest += (td.balance * 0.05)/12
                elif td.planType == 'basic':
                    interest += (td.balance * 0.01) / 12
            rounded = Decimal(interest).quantize(Decimal('0.01'), rounding=ROUND_HALF_UP)
            td.balance = td.balance + float(rounded)
            if interest > 0:
                td.lastInterestAppliedDate = as_of_date

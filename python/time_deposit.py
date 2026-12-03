from decimal import Decimal, ROUND_HALF_UP


class TimeDeposit:
    def __init__(self, id, planType, balance, days):
        self.id = id
        self.planType = planType
        self.balance = balance
        self.days = days


class TimeDepositCalculator:

    def update_balance(self,xs):
        for td in xs:
            interest = 0
            if td.days > 30:
                if td.planType == 'student':
                    if td.days < 366:
                        interest += (td.balance * 0.03)/12
                elif td.planType == 'premium':
                    if td.days > 45:
                        interest += (td.balance * 0.05)/12
                elif td.planType == 'basic':
                    interest += (td.balance * 0.01) / 12
            rounded = Decimal(interest).quantize(Decimal('0.01'), rounding=ROUND_HALF_UP)
            td.balance = td.balance + float(rounded)


def merge(lst1, lst2):
    """Merges two sorted lists.

    >>> merge([1, 3, 5], [2, 4, 6])
    [1, 2, 3, 4, 5, 6]
    >>> merge([], [2, 4, 6])
    [2, 4, 6]
    >>> merge([1, 2, 3], [])
    [1, 2, 3]
    >>> merge([5, 7], [2, 4, 6])
    [2, 4, 5, 6, 7]
    """
    "*** YOUR CODE HERE ***"
    """ Another way of doing this problem
    def merge_helper(lst1, lst2, merged_lst=[]):
        if len(lst1) == 0 and len(lst2) == 0: 
            return merged_lst
        if len(lst1) == 0 or len(lst2) == 0:
            merged_lst += lst1 or lst2
            return merged_lst
        if lst1[0] < lst2[0]:
            merged_lst.append(lst1[0])
            return merge_helper(lst1[1:], lst2)
        elif lst2[0] < lst1[0]:
            merged_lst.append(lst2[0])
            return merge_helper(lst1, lst2[1:])
    return merge_helper(lst1, lst2)
    """

    if len(lst1) == 0 and len(lst2) == 0: return []
    if len(lst1) == 0 or len(lst2) == 0: return lst1 or lst2
    if lst1[0] < lst2[0]: return [lst1[0]] + merge(lst1[1:], lst2)
    else: return [lst2[0]] + merge(lst1, lst2[1:])


class Mint:
    """A mint creates coins by stamping on years.

    The update method sets the mint's stamp to Mint.present_year.

    >>> mint = Mint()
    >>> mint.year
    2021
    >>> dime = mint.create(Dime)
    >>> dime.year
    2021
    >>> Mint.present_year = 2101  # Time passes
    >>> nickel = mint.create(Nickel)
    >>> nickel.year     # The mint has not updated its stamp yet
    2021
    >>> nickel.worth()  # 5 cents + (80 - 50 years)
    35
    >>> mint.update()   # The mint's year is updated to 2101
    >>> Mint.present_year = 2176     # More time passes
    >>> mint.create(Dime).worth()    # 10 cents + (75 - 50 years)
    35
    >>> Mint().create(Dime).worth()  # A new mint has the current year
    10
    >>> dime.worth()     # 10 cents + (155 - 50 years)
    115
    >>> Dime.cents = 20  # Upgrade all dimes!
    >>> dime.worth()     # 20 cents + (155 - 50 years)
    125
    """
    present_year = 2021

    def __init__(self):
        self.update()

    def create(self, coin):
        "*** YOUR CODE HERE ***"
        return coin(self.year)

    def update(self):
        "*** YOUR CODE HERE ***"
        self.year = self.present_year

class Coin:
    def __init__(self, year):
        self.year = year

    def worth(self):
        "*** YOUR CODE HERE ***"
        difference = abs(self.year - Mint.present_year)
        if difference >= 50: return self.cents + (difference - 50)
        return self.cents


class Nickel(Coin):
    cents = 5


class Dime(Coin):
    cents = 10


class VendingMachine:
    """A vending machine that vends some product for some price.

    >>> v = VendingMachine('candy', 10)
    >>> v.vend()
    'Nothing left to vend. Please restock.'
    >>> v.add_funds(15)
    'Nothing left to vend. Please restock. Here is your $15.'
    >>> v.restock(2)
    'Current candy stock: 2'
    >>> v.vend()
    'You must add $10 more funds.'
    >>> v.add_funds(7)
    'Current balance: $7'
    >>> v.vend()
    'You must add $3 more funds.'
    >>> v.add_funds(5)
    'Current balance: $12'
    >>> v.vend()
    'Here is your candy and $2 change.'
    >>> v.add_funds(10)
    'Current balance: $10'
    >>> v.vend()
    'Here is your candy.'
    >>> v.add_funds(15)
    'Nothing left to vend. Please restock. Here is your $15.'

    >>> w = VendingMachine('soda', 2)
    >>> w.restock(3)
    'Current soda stock: 3'
    >>> w.restock(3)
    'Current soda stock: 6'
    >>> w.add_funds(2)
    'Current balance: $2'
    >>> w.vend()
    'Here is your soda.'
    """
    "*** YOUR CODE HERE ***"
    money = 0
    stock = 0

    def __init__(self, item, price):
        self.item = item
        self.price = price

    def vend(self):
        if self.stock == 0:
            return 'Nothing left to vend. Please restock.'
        elif self.money < self.price:
            return f'You must add ${self.price - self.money} more funds.'
        elif self.money - self.price:
            curr_money, self.stock, self.money = self.money - self.price, self.stock - 1, 0
            return f'Here is your {self.item} and ${curr_money} change.' 
        self.stock, self.money = self.stock - 1, 0
        return f'Here is your {self.item}.'
       

    def add_funds(self, funds):
        curr_vend = self.vend()
        if self.stock == 0:
            return curr_vend + f' Here is your ${funds}.'
        self.money += funds
        return f'Current balance: ${self.money}'

    def restock(self, curr_stock):
        self.stock += curr_stock
        return f'Current {self.item} stock: {self.stock}'
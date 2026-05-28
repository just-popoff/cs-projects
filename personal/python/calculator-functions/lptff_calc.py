from math import *

def two_sample_t(x1, x2, s1, s2, n1, n2):
    a = (s1 ** 2) / n1
    b = (s2 ** 2) / n2
    
    numer = x1 - x2
    denom= sqrt(a + b)

    return numer / denom

def welch_df(s1, s2, n1, n2):
    a = (s1 ** 2) / n1
    b = (s2 ** 2) / n2

    numer = (a + b) ** 2
    denom = (a ** 2 / (n1 -  1)) + (b ** 2 / (n2 - 1))

    return numer / denom

def mean_ci_t(x_bar, s, n, t_crit):
    se = s / sqrt(n)
    me = t_crit * se

    numer = x_bar - me
    denom = x_bar + me

    return numer, denom

def prop_ci(p_hat, n, z_crit):
    q_hat = 1 - p_hat

    se = sqrt((p_hat * q_hat) / n)
    me = z_crit * se

    return p_hat - me, p_hat + me

def binomial_exact(n, x, p):
    q = 1 - p
    ncr = factorial(n) / (factorial(x) * factorial(n - x))

    return ncr * p ** x * q ** (n - x)
    
def poisson_exact(lamb, x):
    return (e ** (-lamb) * lamb ** x) / factorial(x)

def poisson_cumulative(lamb, x):
    total = 0

    for i in range(x + 1):
        total += poisson_exact(lamb, i)
    
    return total

def corr_regression(x_vals, y_vals):
    n = len(x_vals)

    if n != len(y_vals):
        return "Error: x and y lists must be same length"

    xbar = sum(x_vals) / n
    ybar = sum(y_vals) / n

    ss_xy = 0
    ss_xx = 0
    ss_yy = 0

    for i in range(n):
        x_diff = x_vals[i] - xbar
        y_diff = y_vals[i] - ybar

        ss_xy += x_diff * y_diff
        ss_xx += x_diff ** 2
        ss_yy += y_diff ** 2

    r = ss_xy / sqrt(ss_xx * ss_yy)
    r2 = r ** 2

    b1 = ss_xy / ss_xx
    b0 = ybar - b1 * xbar

    return r, r2, b1, b0

def f_test(var_top, var_bottom, n_top, n_bottom):
    f_stat = var_top / var_bottom
    df_num = n_top - 1
    df_den = n_bottom - 1

    return f_stat, df_num, df_den

def f_test_two_tail(var1, var2, n1, n2):
    if var1 >= var2:
        f_stat = var1 / var2
        df_num = n1 - 1
        df_den = n2 - 1
    else:
        f_stat = var2 / var1
        df_num = n2 - 1
        df_den = n1 - 1

    return f_stat, df_num, df_den

def factorial(n):
    total = 1
    for i in range(1, n + 1):
        total *= i
    return total

def get_list(prompt):
    user_input = input(prompt) 
    return [float(x) for x in user_input.split()]

def print_result(label, value):
    print(label, round(value, 4))

def pause():
    input("Press Enter...")

def main():
    while True:
        print("\nADMIN 2100 Calc")
        print("1. Tests / CI")
        print("2. Distributions")
        print("3. Corr / Regression")
        print("4. F-Test")
        print("0. Quit")

        choice = input("Choose: ")

        if choice == "0":
            print("Good luck bestie!")
            break

        elif choice == "1":
            print("\nTests / CI")
            print("1. 2-samp t + df")
            print("2. Mean CI t")
            print("3. Prop CI")

            sub = input("Choose: ")

            if sub == "1":
                print("\n2-Sample t + Welch df")

                x1 = float(input("xbar1: "))
                x2 = float(input("xbar2: "))
                s1 = float(input("s1: "))
                s2 = float(input("s2: "))
                n1 = int(input("n1: "))
                n2 = int(input("n2: "))

                t = two_sample_t(x1, x2, s1, s2, n1, n2)
                df = welch_df(s1, s2, n1, n2)

                print("t =", round(t, 4))
                print("df =", round(df, 4))
                print("df table =", floor(df))
                pause()

            elif sub == "2":
                print("\nMean CI using t")

                x_bar = float(input("xbar: "))
                s = float(input("s: "))
                n = int(input("n: "))
                t_crit = float(input("t crit: "))

                low, high = mean_ci_t(x_bar, s, n, t_crit)

                print("Lower =", round(low, 4))
                print("Upper =", round(high, 4))
                pause()

            elif sub == "3":
                print("\nProportion CI")

                p_hat = float(input("p_hat: "))
                n = int(input("n: "))
                z_crit = float(input("z crit: "))

                low, high = prop_ci(p_hat, n, z_crit)

                print("Lower =", round(low, 4))
                print("Upper =", round(high, 4))
                print("Lower % =", round(low * 100, 2))
                print("Upper % =", round(high * 100, 2))
                pause()

            else:
                print("Invalid choice")
                pause()

        elif choice == "2":
            print("\nDistributions")
            print("1. Binomial exact")
            print("2. Pois exact")
            print("3. Pois cum")
            print("4. Pois more than")

            sub = input("Choose: ")

            if sub == "1":
                print("\nBinomial Exact P(X=x)")

                n = int(input("n: "))
                x = int(input("x: "))
                p = float(input("p: "))

                ans = binomial_exact(n, x, p)

                print("P(X=x) =", round(ans, 4))
                pause()

            elif sub == "2":
                print("\nPoisson Exact P(X=x)")

                lamb = float(input("lambda: "))
                x = int(input("x: "))

                ans = poisson_exact(lamb, x)

                print("P(X=x) =", round(ans, 4))
                pause()

            elif sub == "3":
                print("\nPoisson Cumulative P(X<=x)")

                lamb = float(input("lambda: "))
                x = int(input("x: "))

                ans = poisson_cumulative(lamb, x)

                print("P(X<=x) =", round(ans, 4))
                pause()

            elif sub == "4":
                print("\nPoisson More Than P(X>x)")

                lamb = float(input("lambda: "))
                x = int(input("x: "))

                ans = 1 - poisson_cumulative(lamb, x)

                print("P(X>x) =", round(ans, 4))
                pause()

            else:
                print("Invalid choice")
                pause()

        elif choice == "3":
            print("\nCorrelation + Regression")
            print("Enter vals w spaces.")

            x_vals = [float(x) for x in input("x vals: ").split()]
            y_vals = [float(y) for y in input("y vals: ").split()]

            result = corr_regression(x_vals, y_vals)

            if type(result) == str:
                print(result)
            else:
                r, r2, b1, b0 = result

                print("r =", round(r, 4))
                print("r^2 =", round(r2, 4))
                print("b1 =", round(b1, 4))
                print("b0 =", round(b0, 4))
                print("yhat =", round(b0, 4), "+", round(b1, 4), "x")

            pause()

        elif choice == "4":
            print("\nF-Test")
            print("1. General")
            print("2. Two-tail big/top")

            sub = input("Choose: ")

            if sub == "1":
                print("\nGeneral F-Test")

                var_top = float(input("var top: "))
                var_bottom = float(input("var bottom: "))
                n_top = int(input("n top: "))
                n_bottom = int(input("n bottom: "))

                f, dfN, dfD = f_test(var_top, var_bottom, n_top, n_bottom)

                print("F =", round(f, 4))
                print("dfN =", dfN)
                print("dfD =", dfD)
                pause()

            elif sub == "2":
                print("\nTwo-tail F-Test")

                var1 = float(input("var1: "))
                var2 = float(input("var2: "))
                n1 = int(input("n1: "))
                n2 = int(input("n2: "))

                f, dfN, dfD = f_test_two_tail(var1, var2, n1, n2)

                print("F =", round(f, 4))
                print("dfN =", dfN)
                print("dfD =", dfD)
                print("Use alpha/2")
                pause()

            else:
                print("Invalid choice")
                pause()

        else:
            print("Invalid choice")
            pause()
    


main()
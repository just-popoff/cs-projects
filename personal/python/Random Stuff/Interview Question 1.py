"""
Find the median of two sorted arrays

eg.
arr1 = [1, 3, 5]
arr2 = [2, 4, 6]

1, 2, 3, 4, 5, 6 = 3 and 4 = 3.5

median(arr1, arr2) = 3.5
"""

arr1 = [1, 3, 5, 7, 9, 11]
arr2 = [2, 4, 6, 8, 10, 12]

def median(arr1, arr2):
    for i in range(arr1):
        if arr2[i] <= i:
            arr2.append(i)
    return arr2
    
print(median(arr1, arr2))
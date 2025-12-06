user_input = int(input("Enter a whole number with five digits: "))

num1 = user_input// 10000 % 10
num2 = user_input// 1000 % 10
num3 = user_input// 100 % 10
num4 = user_input// 10 % 10
num5 = user_input % 10

print(num1,num2,num3,num4,num5)

for item in str(user_input):
    print(item, end="   ")

#int object is not iterable



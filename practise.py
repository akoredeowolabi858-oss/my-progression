numbers = [10, 3, 7, 1, 9, 4, 2, 8, 5, 6]
numbers.sort()

print("ascending order: ",numbers)
numbers.sort(reverse=True)
print("descending order: ",numbers)


letters = 'fadgchjebi'
ascending_letters = sorted(letters)
print(ascending_letters)

color = 'green','black', 'blue', 'white'
ascending_color = sorted(color)
print(ascending_color)



numbers = [3, 7, 1, 4, 2, 8, 5, 6]
#numbers*=2
print( numbers.index(5, 7 ))

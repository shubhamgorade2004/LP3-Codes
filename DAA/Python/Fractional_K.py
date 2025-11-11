def fractional_knapsack():
    # Step 1: Take number of items
    n = int(input("Enter number of items: "))

    weights = []
    values = []

    # Step 2: Get weight and value for each item
    for i in range(n):
        print(f"\nItem {i+1}:")
        w = float(input("  Enter weight: "))
        v = float(input("  Enter value (profit): "))
        weights.append(w)
        values.append(v)

    # Step 3: Get knapsack capacity
    capacity = float(input("\nEnter knapsack capacity: "))

    # Step 4: Combine items with their value/weight ratio
    items = []
    for i in range(n):
        ratio = values[i] / weights[i]
        items.append((weights[i], values[i], ratio))

    # Step 5: Sort items by ratio in descending order
    items.sort(key=lambda x: x[2], reverse=True)

    # Step 6: Select items
    total_value = 0.0

    print("\nItem selection process:")
    for weight, value, ratio in items:
        if capacity == 0:
            break

        if weight <= capacity:
            total_value += value
            capacity -= weight
            print(f"  Took full item (weight={weight}, value={value})")
        else:
            total_value += capacity * ratio
            print(f"  Took {capacity} weight fraction of item (weight={weight}, value={value})")
            capacity = 0

    # Step 7: Show result
    print(f"\nMaximum value in knapsack = {total_value:.2f}")


# Run the program
if __name__ == "__main__":
    fractional_knapsack()

#•  Write a program to take three integer inputs representing the first term (a), the total number of terms (n), and the common ratio (r) of a Geometric Progression series. The program must generate and print the complete GP series.

# Function to generate Geometric Progression series

def main(self):

    a = int(input())
    if a==0 : 
        print("First Term cannot be zero")
        return
    n = int(input())
    r = int(input())
    gp = a
    for i in range (n):
        print (gp , end = " , ")
        gp = gp * r 
    




if __name__ == "__main__":
    main()
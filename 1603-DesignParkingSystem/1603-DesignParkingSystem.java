// Last updated: 12/21/2026, 10:30:19 AM
1class ParkingSystem {
2    static int big;
3    static int medium;
4    static int small;
5
6    public ParkingSystem(int big, int medium, int small) {
7        this.big = big;
8        this.medium = medium;
9        this.small = small;
10    }
11    
12    public boolean addCar(int carType) {
13        if(carType == 1)
14        {
15            if(this.big > 0)
16            {
17                this.big -= 1;
18                return true;
19            }
20            else
21            {
22                return false;
23            }
24        }
25        if(carType == 2)
26        {
27            if(this.medium > 0)
28            {
29                this.medium -= 1;
30                return true;
31            }
32            else
33            {
34                return false;
35            }
36        }
37        if(carType == 3)
38        {
39            if(this.small > 0)
40            {
41                this.small -= 1;
42                return true;
43            }
44            else
45            {
46                return false;
47            }
48        }
49        return false;
50    }
51}
52
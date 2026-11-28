package xyz.itshark.blog.javaadvent;

public class NoOneKnowsWhatItWorks {

    public Integer doMagic(int a, int b) {

        if(a%2 == 0) {
            return a-b;
        }

        if(a<0 && b<0) {
            return 3*a + 4*b;
        }

        if(a>0 && b>0) {
            if(b%2 == 0) {
                return b *3;
            }
            return a+b;
        }
        if (a > b) {
            return a ;
        }

        if ( a == 0 || b == 0 ) {
            return (a+b) * -1;
        }

        return a * b;
    }
}

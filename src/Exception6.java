public class Exception6 {
    public static void main(String[] args){
        int[] a={45,765,2,5,5};
        ArrayMember(a, 3);
        ArrayMember(a, 5);//here exception has generated bcz out of bound(0-4 index)

    }
    public static void ArrayMember(int[] a, int index)/* throws ArrayIndexOutOfBoundsException*/{
        System.out.println(a[index]);
    }
}

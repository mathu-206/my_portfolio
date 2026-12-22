package String;

public class string_buffer {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("Java");
        sb.append("Programming");
        sb.insert(4, "Language");
        System.out.println(sb);
	}

}

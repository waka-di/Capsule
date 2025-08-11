
public class Person {
	private String name = null;
	private int age = 0;
	
	public Person(String name,int age) {  //カプセル化するためコンストラクタ宣言
		this.name = name;
		this.age = age;
	}
	
	public String getName() {  //getNameでフィールドの値の取得→呼び出し元に返す
		return this.name;
	}
	
	public int getAge() {  //getNameでフィールドの値の取得→呼び出し元に返す
		return this.age;
	}
	
	public void setName(String name) {  //今回はsetNameで名前を書き換える処理だけ。戻り値なし
		this.name = name;
	}
	
	public void setAge(int age) {  
		this.age = age;
	}

}

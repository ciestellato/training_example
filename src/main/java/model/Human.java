// JavaBeansの例
/**
 * ルール①直列化可能
 * ルール②クラスはpublicでパッケージに属する
 * ルール③publicで引数のないコンストラクタを持つ
 * ルール④フィールドはカプセル化する
 */
package model; // ルール②
import java.io.Serializable;

public class Human implements Serializable{ // ルール①②
	// ルール④ ------------------------- ここから
	private String name;
	private int age;
	// ルール④ ------------------------- ここまで
	
	public Human() {} // ルール③
	public Human(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	// ルール④ ------------------------- ここから
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	// ルール④ ------------------------- ここまで
}

import java.lang.*;
import javax.swing.*;
 
public class Test
{
	private JFrame f;
	private JButton b;
	private JTextField t;
	public Test()
	{
		f = new JFrame("Test");
		b = new JButton("Test");
		t = new JTextField();
		b.setBounds(100, 100, 70, 40);
		t.setBounds(190, 100, 70, 40);
		f.add(b);
		f.add(t);
		f.setSize(400, 400);
		f.setLayout(null);
		f.setVisible(true);
	}
}

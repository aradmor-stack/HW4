package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class B4 implements Iterator<String> {
	private String[] strings;
	private int total;
	private int index;

	public B4(String[] strings, int k) {
		this.strings = strings;
		this.total = strings.length * k;
		this.index = 0;
	}

	@Override
	public boolean hasNext() {
		return this.index < this.total;
	}

	@Override
	public String next() {
		if (!hasNext()) {
			throw new NoSuchElementException();
		}
		String result = this.strings[this.index % this.strings.length];
		this.index++;
		return result;
	}
}

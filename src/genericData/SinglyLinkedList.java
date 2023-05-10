package genericData;

import genericData.ListElement;
import genericData.ListException;
import genericData.ListException.ListErrorCode;

public class SinglyLinkedList<T> {
	private ListElement<T> head = null;

	public boolean isEmpty() {
		return (head == null);
	}
	
	// Adding element
	public void add(int position, T o) throws ListException {
		ListElement<T> e = new ListElement<T>(o);
		
		if (position == 0) { // special handling for first position
			e.next = head;
			head = e;
		} else if (position > 0) {
			ListElement<T> cursor = head;
			// note lack of error handling: what if position is too large?
			for (int pos = 1; pos < position; pos++) {
				if (cursor == null) throw new ListException(ListErrorCode.PositionTooSmall);
				cursor = cursor.next;
			}
			// insert *after* element pointed to by cursor
			if (cursor == null) throw new ListException(ListErrorCode.PositionTooLarge);
			e.next = cursor.next;
			cursor.next = e;
		} else {
			throw new ListException(ListErrorCode.PositionTooSmall);
		}
	}
	
	// Getting element
	public T get(int position) throws ListException {
		if (position < 0) throw new ListException(ListErrorCode.PositionTooSmall);
		ListElement<T> cursor = head;
		for (int pos = 0; pos < position; pos++) {
			if (cursor == null) throw new ListException(ListErrorCode.PositionTooLarge);
			cursor = cursor.next;
		}
		if (cursor == null) throw new ListException(ListErrorCode.PositionTooLarge);
		return cursor.getData();
	}
	
	// Removing element
	public T remove(int position) throws ListException {
		T element;
		ListElement<T> cursor = head;
		
		if (position == 0) {
			if (cursor == null) {
				throw new ListException(ListErrorCode.PositionTooLarge);
			}
			element = cursor.getData();
			head = cursor.next;
		}
		else if (position > 0) {
			for (int pos = 1; pos < position; pos++) {
				if (cursor == null) {
					throw new ListException(ListErrorCode.PositionTooLarge);
				}
				cursor = cursor.next;
			}
			if (cursor == null) {
				throw new ListException(ListErrorCode.PositionTooLarge);
			}
			element = cursor.getData();
			cursor.next = cursor.next.next;
		}
		else {
			throw new ListException(ListErrorCode.PositionTooSmall);
		}
		return element;
	}
	
	// Getting the size of the list
	public int size() {
		int count = 0;
		ListElement<T> cursor = head;
		
		if (cursor == null) {
			return 0;
		}
		while (cursor.next != null) {
			count++;
			cursor = cursor.next;
		}
		return count;
	}
	
	// Checking if the list contains an element
	public boolean contains(T elt) {
		boolean contains = false;
		ListElement<T> cursor = head;
		
		while (cursor != null) {
			if (cursor.getData().equals(elt)) {
				contains = true;
			}
			cursor = cursor.next;
		}
		
		return contains;
	}
}

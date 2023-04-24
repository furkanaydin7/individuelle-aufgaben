package listTesting;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeSet;

import listTesting.SampleData;

public class ListTestingModel {
	protected enum COLLECTION_TYPES {ArrayList, LinkedList, TreeSet, HashSet};
	protected enum OPERATION_CHOICES {Add, Find};
	
	/**
	 * Run the defined test, returning the total elapsed time in seconds
	 * @param amountOfData The amount of elements to add to the list
	 * @param listType The type of list to use
	 * @param whereChoice Where to insert the elements in the list
	 * @return the elapsed time in seconds, as a float
	 */
	public float runTest(Integer amountOfData, COLLECTION_TYPES collectionType, OPERATION_CHOICES operationChoice) {
		// Create the data objects in an array
		SampleData[] data = createData(amountOfData);		
		Collection<SampleData> collection = createCollection(amountOfData, collectionType);
		
		// Perform the test
		long startTime;
		if (operationChoice == OPERATION_CHOICES.Add) {
			startTime = System.currentTimeMillis();
			addDataToCollection(data, collection);
		}
		else {
			data = createData(1000000);
			addDataToCollection(data, collection);
			startTime = System.currentTimeMillis();
			findData(amountOfData, data, collection);
		}
		
		long endTime = System.currentTimeMillis();
		return (endTime - startTime) / 1000.0f;
	}

	private SampleData[] createData(Integer amountOfData) {
		SampleData[] data = new SampleData[amountOfData];
		for (int i = 0; i < amountOfData; i++) data[i] = new SampleData();
		return data;
	}
	
	private Collection<SampleData> createCollection(Integer amountOfData, COLLECTION_TYPES collectionType) {
		// Create an empty list of the desired type
		Collection<SampleData> collection = null;
		if (collectionType == COLLECTION_TYPES.ArrayList)
			collection = new ArrayList<>();
		else if (collectionType == COLLECTION_TYPES.LinkedList)
			collection = new LinkedList<>();
		else if (collectionType == COLLECTION_TYPES.TreeSet)
			collection = new TreeSet<>();
		else if (collectionType == COLLECTION_TYPES.HashSet)
			collection = new HashSet<>();	
		return collection;
	}
	
	private void addDataToCollection(SampleData[] data, Collection<SampleData> collection) {
		for (SampleData element : data) {
			collection.add(element);
		}
	}
	
	private boolean findData(Integer amount, SampleData[] data, Collection<SampleData> collection) {
		boolean contains = false;
		for (int i = 0; i < amount; i++) {
			SampleData element = data[(int) (Math.random() * data.length)];
			if (collection.contains(element)) {
				contains = true;
			}
		}
		
		return contains;
	}
}

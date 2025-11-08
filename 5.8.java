public class Stack {
    private Object[] theArray;
    private int topOfStack;

    static final int DEFAULT_CAPACITY = 10;

    /**
     • Установка объема стека по умолчанию
     */
    public Stack() {
        theArray = new Object[ DEFAULT_CAPACITY ];
        topOfStack = -1;
    } // Stack constructor

    /**
     • проверка, пуст ли стек.
     • @return Возвращает true если стек пустой, иначе false.
     */
    boolean isEmpty() {
        return topOfStack == -1;
    } // isEmpty() method

    /**
     • @return возвращает последний добавленный элемент стека
     • Не изменяет стек.
     */
    Object top() {
        if (isEmpty())
            return null;
        return theArray[ topOfStack ];
    } // top() method

    /**
     • Извлекает элемент из стека.
     */
    void pop() {
        if (isEmpty())
            return;
        topOfStack--;
    } // pop() method
}
public class Stack {
    private Object[] theArray;
    private int topOfStack;

    public Stack() {
        theArray = new Object[10];
        topOfStack = -1;
    }

    /**
     • Возвращает и удаляет верхний элемент стека
     */
    Object topAndPop() {
        if (isEmpty())
            return null;
        return theArray[topOfStack--];
    } // topAndPop() method

    /**
     • Добавляет новый элемент в стек
     • @param x – добавляемый объект.
     */
    void push(Object x) {
        if (topOfStack + 1 == theArray.length)
            doubleArray();
        theArray[++topOfStack] = x;
    } // push(Object) method

    /**
     • Очистка стека
     */
    void makeEmpty() {
        topOfStack = -1;
    } // makeEmpty() method

    /**
     • Внутренний метод удвоения размера стека.
     */
    private void doubleArray() {
        Object[] newArray;
        newArray = new Object[theArray.length * 2];
        // копируем содержимое в новый массив
        System.arraycopy(theArray, 0, newArray, 0, theArray.length);
        theArray = newArray;
    } // doubleArray() method

    /**
     • Проверка: пуст ли стек
     */
    boolean isEmpty() {
        return topOfStack == -1;
    }
}
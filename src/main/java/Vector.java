public class Vector {
    private double[] doubElements;

    public Vector(double[] _elements) {
        //TODO Task 1.1
        doubElements = _elements;
    }

    public double getElementatIndex(int _index) {
        //TODO Task 1.2
        if ((doubElements.length > _index) && (_index >= 0)) {
            return (doubElements[_index]);
        }
        return -1;
    }

    public void setElementatIndex(double _value, int _index) {
        if ((doubElements.length > _index) && (_index >= 0)) {
            doubElements[_index] = _value;
        } else {
            doubElements[(doubElements.length)-1] = _value;
        }
        //TODO Task 1.3
    }

    public double[] getAllElements() {
        //TODO Task 1.4
        return doubElements;
    }

    public int getVectorSize() {
        //TODO Task 1.5
        return doubElements.length;
    }

    public Vector reSize(int _size) {
        //TODO Task 1.6
        if ((_size == doubElements.length) || (_size <= 0)) {
            Vector unchangedVector = new Vector(doubElements);
            return unchangedVector;
        }
        if ((_size < doubElements.length)) {
            double[] newDoubElements = new double[_size];
            for (int i = 0; i < _size; i++) {
                newDoubElements[i] = doubElements[i];
            }
            Vector newVector = new Vector(newDoubElements);
            return newVector;
        }
        double[] newerDoubElements = new double[_size];
        int difference = _size - doubElements.length;
        int i = 0;
        while (i < doubElements.length) {
            newerDoubElements[i] = doubElements[i];
            i++;
        }
        for (int j = i; j < (i+difference); j++) {
            newerDoubElements[j] = -1.0;
        }
        Vector newerVector = new Vector(newerDoubElements);
        return newerVector;
    }

    public Vector add(Vector _v) {
        //TODO Task 1.7
        if ((_v.getVectorSize()) > (doubElements.length)) {
            Vector addVector = new Vector(doubElements);
            addVector.reSize(_v.getVectorSize());
            for (int i = 0; i < _v.getVectorSize(); i++) {
                _v.setElementatIndex((addVector.getElementatIndex(i)+ _v.getElementatIndex(i)), i);
            }
            return _v;
        } else {
            Vector addVector = new Vector(doubElements);
            _v.reSize(addVector.getVectorSize());
            for (int i = 0; i < addVector.getVectorSize(); i++) {
                addVector.setElementatIndex((addVector.getElementatIndex(i)+ _v.getElementatIndex(i)), i);
            }
            return addVector;
        }
    }

    public Vector subtraction(Vector _v) {
        //TODO Task 1.8
        if ((_v.getVectorSize()) > (doubElements.length)) {
            Vector subVector = new Vector(doubElements);
            subVector.reSize(_v.getVectorSize());
            for (int i = 0; i < _v.getVectorSize(); i++) {
                _v.setElementatIndex((subVector.getElementatIndex(i)- _v.getElementatIndex(i)), i);
            }
            return _v;
        } else {
            Vector subVector = new Vector(doubElements);
            _v.reSize(subVector.getVectorSize());
            for (int i = 0; i < subVector.getVectorSize(); i++) {
                subVector.setElementatIndex((subVector.getElementatIndex(i)- _v.getElementatIndex(i)), i);
            }
            return subVector;
        }
    }

    public double dotProduct(Vector _v) {
        //TODO Task 1.9
        Vector mainVector = new Vector(doubElements);
        double dotProduct = 0.0;
        if ((_v.getVectorSize()) > (doubElements.length)) {
            mainVector.reSize(_v.getVectorSize());
            for (int i = 0; i < _v.getVectorSize(); i++) {
                dotProduct = dotProduct + (mainVector.getElementatIndex(i)*_v.getElementatIndex(i));
            }
        } else {
            _v.reSize(mainVector.getVectorSize());
            for (int i = 0; i < mainVector.getVectorSize(); i++) {
                dotProduct = dotProduct + (mainVector.getElementatIndex(i)*_v.getElementatIndex(i));
            }
        }
        return dotProduct;
    }

    public double cosineSimilarity(Vector _v) {
        //TODO Task 1.10
        double CS = 0.0;
        double d1 = 0.0;
        double d2 = 0.0;
        Vector mainVector = new Vector(doubElements);
        if (mainVector.getVectorSize() > _v.getVectorSize()) {
            _v.reSize(mainVector.getVectorSize());
            _v = _v.reSize(doubElements.length);
        } else {
            mainVector.reSize(_v.getVectorSize());
            mainVector = mainVector.reSize(_v.getVectorSize());
        }
        for (int i = 0; i < mainVector.getVectorSize(); i++) {
            d1 = d1 + (mainVector.getElementatIndex(i) * mainVector.getElementatIndex(i));
        }
        d1 = Math.sqrt(d1);
        for (int i = 0; i < mainVector.getVectorSize(); i++) {
            d2 = d2 + (_v.getElementatIndex(i) * _v.getElementatIndex(i));
        }
        d2 = Math.sqrt(d2);
        CS = dotProduct(_v);
        double denominator = d1 * d2;
        CS = CS / denominator;
        return CS;
    }

    @Override
    public boolean equals(Object _obj) {
        Vector v = (Vector) _obj;
        boolean boolEquals = true;
        //TODO Task 1.11
        try {
            for (int i = 0; i < v.getVectorSize(); i++) {
                if (v.getElementatIndex(i) != doubElements[i]) {
                    boolEquals = false;
                }
            }
        } catch (Exception e) {
            boolEquals = false;
        }
        return boolEquals;
    }

    @Override
    public String toString() {
        StringBuilder mySB = new StringBuilder();
        for (int i = 0; i < this.getVectorSize(); i++) {
            mySB.append(String.format("%.5f", doubElements[i])).append(",");
        }
        mySB.delete(mySB.length() - 1, mySB.length());
        return mySB.toString();
    }
}

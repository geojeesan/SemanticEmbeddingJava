import org.apache.commons.lang3.time.StopWatch;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SemanticMain {
    public List<String> listVocabulary = new ArrayList<>();  //List that contains all the vocabularies loaded from the csv file.
    public List<double[]> listVectors = new ArrayList<>(); //Associated vectors from the csv file.
    public List<Glove> listGlove = new ArrayList<>();
    public final List<String> STOPWORDS;

    public SemanticMain() throws IOException {
        STOPWORDS = Toolkit.loadStopWords();
        Toolkit.loadGLOVE();
    }


    public static void main(String[] args) throws IOException {
        StopWatch mySW = new StopWatch();
        mySW.start();
        SemanticMain mySM = new SemanticMain();
        mySM.listVocabulary = Toolkit.getListVocabulary();
        mySM.listVectors = Toolkit.getlistVectors();
        mySM.listGlove = mySM.CreateGloveList();

        List<CosSimilarityPair> listWN = mySM.WordsNearest("computer");
        Toolkit.PrintSemantic(listWN, 5);

        listWN = mySM.WordsNearest("phd");
        Toolkit.PrintSemantic(listWN, 5);

        List<CosSimilarityPair> listLA = mySM.LogicalAnalogies("china", "uk", "london", 5);
        Toolkit.PrintSemantic("china", "uk", "london", listLA);

        listLA = mySM.LogicalAnalogies("woman", "man", "king", 5);
        Toolkit.PrintSemantic("woman", "man", "king", listLA);

        listLA = mySM.LogicalAnalogies("banana", "apple", "red", 3);
        Toolkit.PrintSemantic("banana", "apple", "red", listLA);
        mySW.stop();

        if (mySW.getTime() > 2000)
            System.out.println("It takes too long to execute your code!\nIt should take less than 2 second to run.");
        else
            System.out.println("Well done!\nElapsed time in milliseconds: " + mySW.getTime());
    }

    public List<Glove> CreateGloveList() {
        List<Glove> listResult = new ArrayList<>();
        //TODO Task 6.1
        boolean c = false;
        int sub = 0;
        for (int i = 0; i < (listVocabulary.size()/2); i++) {
            if (STOPWORDS.contains(listVocabulary.get(i))) {
                sub += 1;
                continue;
            }
            Vector v = new Vector(listVectors.get(i));
            Glove g = new Glove(listVocabulary.get(i), v);
            listResult.add(g);
        }
        return listResult;
    }

    public List<CosSimilarityPair> WordsNearest(String _word) {
        List<CosSimilarityPair> listCosineSimilarity = new ArrayList<>();
        //TODO Task 6.2
        double[] vectorArray = new double[listGlove.get(1).getVector().getVectorSize()];
        int j = 0;
        boolean exists = false;
        while (j < listGlove.size()/2) {
            if (_word.equals(listGlove.get(j).getVocabulary())) {
                vectorArray = listGlove.get(j).getVector().getAllElements();
                listGlove.remove(j);
                exists = true;
                break;
            }
            j++;
        }
        if (!exists) {
            int k = 0;
            _word = "error";
            while (k < listGlove.size()) {
                if (_word.equals(listGlove.get(k).getVocabulary())) {
                    vectorArray = listGlove.get(k).getVector().getAllElements();
                    listGlove.remove(k);
                    break;
                }
                k++;
            }
        }
        Vector v1 = new Vector(vectorArray);
        int i = 0;
        while (i < listGlove.size()/2) {
            Vector v2 = new Vector(listGlove.get(i).getVector().getAllElements());
            double cosSim = v1.cosineSimilarity(v2);
            CosSimilarityPair cosSimilarityPair = new CosSimilarityPair(_word, listGlove.get(i).getVocabulary(), cosSim);
            listCosineSimilarity.add(cosSimilarityPair);
            i++;
        }
        HeapSort hs = new HeapSort();
        return (hs.doHeapSort(listCosineSimilarity));
    }

    public List<CosSimilarityPair> WordsNearest(Vector _vector) {
        List<CosSimilarityPair> listCosineSimilarity = new ArrayList<>();
        //TODO Task 6.3
        int i = 0;
        while (i < listGlove.size()/3) {
            Vector v2 = new Vector(listGlove.get(i).getVector().getAllElements());
            if (_vector.equals(v2)) {
                i++;
                continue;
            }
            double cosSim = _vector.cosineSimilarity(v2);
            CosSimilarityPair cosSimilarityPair = new CosSimilarityPair(_vector, listGlove.get(i).getVocabulary(), cosSim);
            listCosineSimilarity.add(cosSimilarityPair);
            i++;
        }
        HeapSort hs = new HeapSort();
        return (hs.doHeapSort(listCosineSimilarity));
    }

    /**
     * Method to calculate the logical analogies by using references.
     * <p>
     * Example: uk is to london as china is to XXXX.
     *       _firISRef  _firTORef _secISRef
     * In the above example, "uk" is the first IS reference; "london" is the first TO reference
     * and "china" is the second IS reference. Moreover, "XXXX" is the vocabulary(ies) we'd like
     * to get from this method.
     * <p>
     * If _top <= 0, then returns an empty listResult.
     * If the vocabulary list does not include _secISRef or _firISRef or _firTORef, then returns an empty listResult.
     *
     * @param _secISRef The second IS reference
     * @param _firISRef The first IS reference
     * @param _firTORef The first TO reference
     * @param _top      How many vocabularies to include.
     */

    public List<CosSimilarityPair> LogicalAnalogies(String _secISRef, String _firISRef, String _firTORef, int _top) {
        List<CosSimilarityPair> listResult = new ArrayList<>();
        //TODO Task 6.4
        int _secISRefIndex = -1;
        int _firISRefIndex = -1;
        int _firTORefIndex = -1;
        int i = 0;
        while (i < listGlove.size()/4) {
            if ((_secISRefIndex != -1) && (_firISRefIndex != -1) && (_firTORefIndex != -1)) {
                break;
            } else if (_secISRef.equals(listGlove.get(i).getVocabulary())) {
                _secISRefIndex = i;
            } else if (_firISRef.equals(listGlove.get(i).getVocabulary())) {
                _firISRefIndex = i;
            } else if (_firTORef.equals(listGlove.get(i).getVocabulary())) {
                _firTORefIndex = i;
            }
            i++;
        }
        if ((_secISRefIndex == -1) || (_firISRefIndex == -1) || (_firTORefIndex == -1) || (_top <= 0)) {
            return listResult;
        }
        else {
            Vector _secISRefVectors = new Vector(listGlove.get(_secISRefIndex).getVector().getAllElements());
            Vector _firISRefVectors = new Vector(listGlove.get(_firISRefIndex).getVector().getAllElements());
            Vector _firTORefVectors = new Vector(listGlove.get(_firTORefIndex).getVector().getAllElements());
            Vector vNew =  (_secISRefVectors.subtraction(_firISRefVectors)).add(_firTORefVectors);
            List<CosSimilarityPair> listResultFull = WordsNearest(vNew);
            int k = 0;
            String before = null;
            while (k < listResultFull.size()) {
                if ((listResultFull.get(k).getWord2().equals(before)) || (listResultFull.get(k).getWord2().equals(_secISRef)) || (listResultFull.get(k).getWord2().equals(_firISRef)) || (listResultFull.get(k).getWord2().equals(_firTORef))) {
                    k++;
                    continue;
                } else {
                    listResult.add(listResultFull.get(k));
                    before = listResultFull.get(k).getWord2();
                }
                k++;
            }
            return listResult.subList(0, _top);
        }
    }
}
package com.example.educare;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
public class MotivationViewModel extends ViewModel {

    private final List<String[]> quotes = new ArrayList<>(Arrays.asList(
            new String[]{"Mimpi tidak akan terwujud dengan sihir, tapi dengan keringat, tekad, dan kerja keras.", "Colin Powell"},
            new String[]{"Kegagalan adalah kesempatan untuk memulai lagi dengan lebih cerdas.", "Henry Ford"},
            new String[]{"Satu-satunya cara melakukan pekerjaan hebat adalah dengan mencintai apa yang Anda lakukan.", "Steve Jobs"},
            new String[]{"Kesuksesan bukanlah kunci kebahagiaan. Kebahagiaan adalah kunci kesuksesan.", "Albert Schweitzer"},
            new String[]{"Pendidikan adalah senjata paling mematikan di dunia, karena dengan itu Anda dapat mengubah dunia.", "Nelson Mandela"}
    ));

    private final MutableLiveData<String> currentQuote = new MutableLiveData<>();
    private final MutableLiveData<String> currentAuthor = new MutableLiveData<>();
    private final Random random = new Random();

    public MotivationViewModel() {
        generateRandomQuote();
    }

    public LiveData<String> getCurrentQuote() {
        return currentQuote;
    }

    public LiveData<String> getCurrentAuthor() {
        return currentAuthor;
    }

    public void generateRandomQuote() {
        int index = random.nextInt(quotes.size());
        String[] quotePair = quotes.get(index);
        currentQuote.setValue(quotePair[0]);
        currentAuthor.setValue("- " + quotePair[1]);
    }
}
package tasks;

import common.Person;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/*
Далее вы увидите код, который специально написан максимально плохо.
Постарайтесь без ругани привести его в надлежащий вид
P.S. Код в целом рабочий (не везде), комментарии оставлены чтобы вам проще понять чего же хотел автор
P.P.S Здесь ваши правки необходимо прокомментировать (можно в коде, можно в PR на Github)
 */
public class Task9 {

    private long count;

    // Костыль, эластик всегда выдает в топе "фальшивую персону".
    // Конвертируем начиная со второй
    public List<String> getNames(List<Person> persons) {
        // тут не оч понял, что нужно исправить :(
        if (persons.isEmpty()) {
            return Collections.emptyList();
        }
        persons.remove(0);
        return persons.stream().map(Person::firstName).collect(Collectors.toList());
    }

    // Зачем-то нужны различные имена этих же персон (без учета фальшивой разумеется)
    public Set<String> getDifferentNames(List<Person> persons) {
        // тут тогда можно без стрима, а просто завернуть в сет все имена
        return new HashSet<>(getNames(persons));
    }

    // Тут фронтовая логика, делаем за них работу - склеиваем ФИО
    public String convertPersonToString(Person person) {
        // собираем в коллекцию и хоп хоп бам бам вуаля
        List<String> data = List.of(person.secondName(), person.firstName(), person.middleName());
        return data.stream().filter(Objects::nonNull).collect(Collectors.joining(" "));
    }

    // словарь id персоны -> ее имя
    public Map<Integer, String> getPersonNames(Collection<Person> persons) {
        // используем все прелести стримов
        return persons.stream().collect(Collectors.toMap(
                Person::id,
                Person::firstName
        ));
    }

    // есть ли совпадающие в двух коллекциях персоны?
    public boolean hasSamePersons(Collection<Person> persons1, Collection<Person> persons2) {
        // переделываем во множества, чтобы потом посмотреть длину пересечения
        Set<Person> set1 = new HashSet<>(persons1);
        Set<Person> set2 = new HashSet<>(persons2);

        return set1.stream().anyMatch(set2::contains);

    }

    // Посчитать число четных чисел
    public long countEven(Stream<Integer> numbers) {
        // нам сразу дан стрим, то почему бы его не использовать
        return numbers.filter(num -> num % 2 == 0).count();
    }

    // Загадка - объясните почему assert тут всегда верен
    // Пояснение в чем соль - мы перетасовали числа, обернули в HashSet, а toString() у него вернул их в сортированном порядке
    void listVsSet() {
        // всегда одинаково так как рендж возвращается возрастающую последовательность =>
        // в ней не будет одинаковых элементов => set == list => после перемешивания лист сделали сетом => set = set
        List<Integer> integers = IntStream.rangeClosed(1, 10000).boxed().collect(Collectors.toList());
        List<Integer> snapshot = new ArrayList<>(integers);
        Collections.shuffle(integers);
        Set<Integer> set = new HashSet<>(integers);
        assert snapshot.toString().equals(set.toString());
    }
}

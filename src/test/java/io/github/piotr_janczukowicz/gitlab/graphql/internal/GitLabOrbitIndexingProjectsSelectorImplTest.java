package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitIndexingProjectsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"gaps\":1" + "," + "\"indexed\":1" + "," + "\"notIndexed\":1" + ","
            + "\"total\":1" + "," + "\"totalKnown\":1" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitIndexingProjectsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.gaps());
        values.add(selector.indexed());
        values.add(selector.notIndexed());
        values.add(selector.total());
        values.add(selector.totalKnown());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitIndexingProjectsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitIndexingProjectsSelectorImpl::new,
                GitLabOrbitIndexingProjectsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1);
    }
}

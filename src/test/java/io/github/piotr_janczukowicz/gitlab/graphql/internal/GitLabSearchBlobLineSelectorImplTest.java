package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSearchBlobLineSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"highlights\":[[1]]" + "," + "\"lineNumber\":1" + "," + "\"text\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSearchBlobLineSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.highlights());
        values.add(selector.lineNumber());
        values.add(selector.text());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSearchBlobLineSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSearchBlobLineSelectorImpl::new,
                GitLabSearchBlobLineSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(List.of(1)), 1, "x");
    }
}

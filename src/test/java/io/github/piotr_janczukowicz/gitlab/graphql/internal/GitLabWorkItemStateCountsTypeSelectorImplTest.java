package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemStateCountsTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"all\":1" + "," + "\"closed\":1" + "," + "\"opened\":1" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemStateCountsTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.all());
        values.add(selector.closed());
        values.add(selector.opened());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemStateCountsTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemStateCountsTypeSelectorImpl::new,
                GitLabWorkItemStateCountsTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1);
    }
}

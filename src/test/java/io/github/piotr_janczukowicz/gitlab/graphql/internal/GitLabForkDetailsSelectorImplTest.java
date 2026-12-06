package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabForkDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"ahead\":1" + "," + "\"behind\":1" + "," + "\"hasConflicts\":true"
            + "," + "\"isSyncing\":true" + "}";

    private static List<Object> readWithArguments(final GitLabForkDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ahead());
        values.add(selector.behind());
        values.add(selector.hasConflicts());
        values.add(selector.isSyncing());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabForkDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabForkDetailsSelectorImpl::new, GitLabForkDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, true, true);
    }
}

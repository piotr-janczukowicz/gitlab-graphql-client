package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBoardEpicUserPreferencesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"collapsed\":true" + "}";

    private static List<Object> readWithArguments(final GitLabBoardEpicUserPreferencesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.collapsed());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBoardEpicUserPreferencesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabBoardEpicUserPreferencesSelectorImpl::new,
                GitLabBoardEpicUserPreferencesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}

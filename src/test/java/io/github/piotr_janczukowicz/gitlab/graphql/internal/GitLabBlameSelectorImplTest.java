package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBlameSelectorImplTest {

    private static final String RESPONSE = "{" + "\"firstLine\":\"x\"" + "," + "\"groups\":[{\"lineno\": 1}]" + "}";

    private static List<Object> readWithArguments(final GitLabBlameSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.firstLine());
        values.add(selector.groups(GitLabGroupsSelector::lineno));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBlameSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabBlameSelectorImpl::new, GitLabBlameSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of(1));
    }
}

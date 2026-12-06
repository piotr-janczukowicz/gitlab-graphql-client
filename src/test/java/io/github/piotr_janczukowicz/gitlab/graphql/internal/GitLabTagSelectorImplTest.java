package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTagSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"commit\":{\"authorEmail\": \"x\"}" + "," + "\"message\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabTagSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commit(GitLabCommitSelector::authorEmail));
        values.add(selector.message());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTagSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabTagSelectorImpl::new, GitLabTagSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}

package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestConflictSectionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestConflictSelectorImplTest {

    private static final String RESPONSE = "{" + "\"content\":\"x\"" + "," + "\"ourPath\":\"x\"" + ","
            + "\"sections\":[{\"ourLines\": [\"x\"]}]" + "," + "\"theirPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestConflictSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.content());
        values.add(selector.ourPath());
        values.add(selector.sections(GitLabMergeRequestConflictSectionSelector::ourLines));
        values.add(selector.theirPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestConflictSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestConflictSelectorImpl::new,
                GitLabMergeRequestConflictSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", List.of(List.of("x")), "x");
    }
}

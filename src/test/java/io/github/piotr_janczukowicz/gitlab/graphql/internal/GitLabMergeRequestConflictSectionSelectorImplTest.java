package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestConflictSectionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"ourLines\":[\"x\"]" + "," + "\"sectionId\":\"x\"" + "," + "\"theirLines\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestConflictSectionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ourLines());
        values.add(selector.sectionId());
        values.add(selector.theirLines());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestConflictSectionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestConflictSectionSelectorImpl::new,
                GitLabMergeRequestConflictSectionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", List.of("x"));
    }
}

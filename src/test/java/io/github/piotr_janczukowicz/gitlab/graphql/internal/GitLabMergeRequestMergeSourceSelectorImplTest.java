package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestMergeSourceSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"commitSha\":\"x\"" + "," + "\"mergeRequest\":{\"allowCollaboration\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestMergeSourceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commitSha());
        values.add(selector.mergeRequest(GitLabMergeRequestSelector::allowCollaboration));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestMergeSourceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestMergeSourceSelectorImpl::new,
                GitLabMergeRequestMergeSourceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true);
    }
}

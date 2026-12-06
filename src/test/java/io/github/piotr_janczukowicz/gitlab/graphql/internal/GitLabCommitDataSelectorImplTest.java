package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCommitDataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"ageMapClass\":\"x\"" + "," + "\"authorAvatar\":\"x\"" + ","
            + "\"commitAuthorLink\":\"x\"" + "," + "\"commitLink\":\"x\"" + "," + "\"previousBlamePath\":\"x\"" + ","
            + "\"projectBlameLink\":\"x\"" + "," + "\"timeAgoTooltip\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCommitDataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ageMapClass());
        values.add(selector.authorAvatar());
        values.add(selector.commitAuthorLink());
        values.add(selector.commitLink());
        values.add(selector.previousBlamePath());
        values.add(selector.projectBlameLink());
        values.add(selector.timeAgoTooltip());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCommitDataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCommitDataSelectorImpl::new, GitLabCommitDataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", "x");
    }
}

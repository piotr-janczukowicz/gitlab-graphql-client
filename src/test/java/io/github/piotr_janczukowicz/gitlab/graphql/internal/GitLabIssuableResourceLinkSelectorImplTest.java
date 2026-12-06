package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableResourceLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIssuableResourceLinkSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"issue\":{\"blocked\": true}" + ","
            + "\"link\":\"x\"" + "," + "\"linkText\":\"x\"" + "," + "\"linkType\":\"general\"" + "}";

    private static List<Object> readWithArguments(final GitLabIssuableResourceLinkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.issue(GitLabIssueSelector::blocked));
        values.add(selector.link());
        values.add(selector.linkText());
        values.add(selector.linkType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabIssuableResourceLinkSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabIssuableResourceLinkSelectorImpl::new,
                GitLabIssuableResourceLinkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x", "x", GitLabIssuableResourceLinkType.GENERAL);
    }
}

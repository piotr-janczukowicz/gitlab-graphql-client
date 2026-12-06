package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityExternalIssueLinkSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityFindingExternalIssueLinkCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"externalIssueLink\":{\"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabSecurityFindingExternalIssueLinkCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.externalIssueLink(GitLabVulnerabilityExternalIssueLinkSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityFindingExternalIssueLinkCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityFindingExternalIssueLinkCreatePayloadSelectorImpl::new,
                GitLabSecurityFindingExternalIssueLinkCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}

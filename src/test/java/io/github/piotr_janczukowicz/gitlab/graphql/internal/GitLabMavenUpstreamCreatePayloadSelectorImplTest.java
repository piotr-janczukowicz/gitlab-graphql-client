package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamDetailsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMavenUpstreamCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"upstream\":{\"cacheValidityHours\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabMavenUpstreamCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.upstream(GitLabMavenUpstreamDetailsSelector::cacheValidityHours));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMavenUpstreamCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMavenUpstreamCreatePayloadSelectorImpl::new,
                GitLabMavenUpstreamCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), 1);
    }
}

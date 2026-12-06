package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeleteJobsResponseSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAdminSidekiqQueuesDeleteJobsPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"result\":{\"completed\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabAdminSidekiqQueuesDeleteJobsPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.result(GitLabDeleteJobsResponseSelector::completed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAdminSidekiqQueuesDeleteJobsPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAdminSidekiqQueuesDeleteJobsPayloadSelectorImpl::new,
                GitLabAdminSidekiqQueuesDeleteJobsPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), true);
    }
}

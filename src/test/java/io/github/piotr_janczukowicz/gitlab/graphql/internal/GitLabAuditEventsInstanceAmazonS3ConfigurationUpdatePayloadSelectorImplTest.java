package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAmazonS3ConfigurationTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabAuditEventsInstanceAmazonS3ConfigurationUpdatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"instanceAmazonS3Configuration\":{\"accessKeyXid\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabAuditEventsInstanceAmazonS3ConfigurationUpdatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(
                selector.instanceAmazonS3Configuration(GitLabInstanceAmazonS3ConfigurationTypeSelector::accessKeyXid));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAuditEventsInstanceAmazonS3ConfigurationUpdatePayloadSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitLabAuditEventsInstanceAmazonS3ConfigurationUpdatePayloadSelectorImpl::new,
                        GitLabAuditEventsInstanceAmazonS3ConfigurationUpdatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}

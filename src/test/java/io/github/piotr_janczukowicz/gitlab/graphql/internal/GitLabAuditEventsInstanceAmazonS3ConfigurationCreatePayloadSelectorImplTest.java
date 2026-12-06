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
class GitLabAuditEventsInstanceAmazonS3ConfigurationCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"instanceAmazonS3Configuration\":{\"accessKeyXid\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabAuditEventsInstanceAmazonS3ConfigurationCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(
                selector.instanceAmazonS3Configuration(GitLabInstanceAmazonS3ConfigurationTypeSelector::accessKeyXid));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAuditEventsInstanceAmazonS3ConfigurationCreatePayloadSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitLabAuditEventsInstanceAmazonS3ConfigurationCreatePayloadSelectorImpl::new,
                        GitLabAuditEventsInstanceAmazonS3ConfigurationCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}

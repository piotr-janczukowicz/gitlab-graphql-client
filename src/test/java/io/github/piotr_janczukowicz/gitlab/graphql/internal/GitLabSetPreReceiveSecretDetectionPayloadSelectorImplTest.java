package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSetPreReceiveSecretDetectionPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"preReceiveSecretDetectionEnabled\":true" + "," + "\"secretPushProtectionEnabled\":true" + ","
            + "\"warnings\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabSetPreReceiveSecretDetectionPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.preReceiveSecretDetectionEnabled());
        values.add(selector.secretPushProtectionEnabled());
        values.add(selector.warnings());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSetPreReceiveSecretDetectionPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSetPreReceiveSecretDetectionPayloadSelectorImpl::new,
                GitLabSetPreReceiveSecretDetectionPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), true, true, List.of("x"));
    }
}

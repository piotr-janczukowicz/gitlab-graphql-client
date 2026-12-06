package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileValidationStatusEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastSiteTokenCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"id\":\"x\"" + "," + "\"status\":\"NONE\"" + "," + "\"token\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDastSiteTokenCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.id());
        values.add(selector.status());
        values.add(selector.token());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastSiteTokenCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDastSiteTokenCreatePayloadSelectorImpl::new,
                GitLabDastSiteTokenCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x", GitLabDastSiteProfileValidationStatusEnum.NONE, "x");
    }
}

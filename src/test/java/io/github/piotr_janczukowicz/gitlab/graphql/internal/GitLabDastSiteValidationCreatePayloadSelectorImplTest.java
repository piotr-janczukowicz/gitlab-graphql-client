package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileValidationStatusEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastSiteValidationCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"id\":\"x\"" + "," + "\"status\":\"NONE\"" + "}";

    private static List<Object> readWithArguments(final GitLabDastSiteValidationCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.id());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastSiteValidationCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDastSiteValidationCreatePayloadSelectorImpl::new,
                GitLabDastSiteValidationCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x", GitLabDastSiteProfileValidationStatusEnum.NONE);
    }
}

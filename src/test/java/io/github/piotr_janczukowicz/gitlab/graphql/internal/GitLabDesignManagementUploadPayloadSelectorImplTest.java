package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDesignManagementUploadPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"designs\":[{\"description\": \"x\"}]" + ","
                    + "\"errors\":[\"x\"]" + "," + "\"skippedDesigns\":[{\"description\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabDesignManagementUploadPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.designs(GitLabDesignSelector::description));
        values.add(selector.errors());
        values.add(selector.skippedDesigns(GitLabDesignSelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDesignManagementUploadPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDesignManagementUploadPayloadSelectorImpl::new,
                GitLabDesignManagementUploadPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), List.of("x"), List.of("x"));
    }
}

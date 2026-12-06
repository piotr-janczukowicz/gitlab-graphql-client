package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFileUploadSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUploadCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"alt\":\"x\"" + "," + "\"clientMutationId\":\"x\"" + ","
            + "\"errors\":[\"x\"]" + "," + "\"fullPath\":\"x\"" + "," + "\"markdown\":\"x\"" + ","
            + "\"upload\":{\"id\": \"x\"}" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabUploadCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.alt());
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.fullPath());
        values.add(selector.markdown());
        values.add(selector.upload(GitLabFileUploadSelector::id));
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUploadCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUploadCreatePayloadSelectorImpl::new,
                GitLabUploadCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", List.of("x"), "x", "x", "x", "x");
    }
}

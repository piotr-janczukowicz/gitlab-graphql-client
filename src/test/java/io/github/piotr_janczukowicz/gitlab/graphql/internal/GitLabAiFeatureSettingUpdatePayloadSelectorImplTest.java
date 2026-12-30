package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFeatureSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionErrorCode;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFeatureSettingUpdatePayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"aiFeatureSettings\":[{\"compatibleLlms\": [\"x\"]}]" + "," + "\"clientMutationId\":\"x\"" + ","
                    + "\"errorCodes\":[\"MODEL_REQUIRES_CREDITS\"]" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabAiFeatureSettingUpdatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiFeatureSettings(GitLabAiFeatureSettingSelector::compatibleLlms));
        values.add(selector.clientMutationId());
        values.add(selector.errorCodes());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFeatureSettingUpdatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFeatureSettingUpdatePayloadSelectorImpl::new,
                GitLabAiFeatureSettingUpdatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(List.of("x")),
                        "x",
                        List.of(GitLabAiModelSelectionErrorCode.MODEL_REQUIRES_CREDITS),
                        List.of("x"));
    }
}

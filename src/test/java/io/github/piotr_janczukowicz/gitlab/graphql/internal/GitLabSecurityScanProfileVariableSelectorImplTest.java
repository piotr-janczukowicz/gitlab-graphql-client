package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileVariableOptionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileVariableValueType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanProfileVariableSelectorImplTest {

    private static final String RESPONSE = "{" + "\"ciKeyword\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"envVar\":\"x\"" + "," + "\"inputName\":\"x\"" + "," + "\"key\":\"x\"" + "," + "\"label\":\"x\"" + ","
            + "\"max\":1" + "," + "\"min\":1" + "," + "\"options\":[{\"text\": \"x\"}]" + "," + "\"placeholder\":\"x\""
            + "," + "\"triggerType\":\"DEFAULT_BRANCH_PIPELINE\"" + "," + "\"valueType\":\"BOOLEAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityScanProfileVariableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ciKeyword());
        values.add(selector.description());
        values.add(selector.envVar());
        values.add(selector.inputName());
        values.add(selector.key());
        values.add(selector.label());
        values.add(selector.max());
        values.add(selector.min());
        values.add(selector.options(GitLabSecurityScanProfileVariableOptionSelector::text));
        values.add(selector.placeholder());
        values.add(selector.triggerType());
        values.add(selector.valueType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityScanProfileVariableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityScanProfileVariableSelectorImpl::new,
                GitLabSecurityScanProfileVariableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        1,
                        1,
                        List.of("x"),
                        "x",
                        GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE,
                        GitLabSecurityScanProfileVariableValueType.BOOLEAN);
    }
}

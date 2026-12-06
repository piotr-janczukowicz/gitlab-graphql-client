package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleStandardPermission;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomizableStandardPermissionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"availableFor\":[\"x\"]" + "," + "\"description\":\"x\"" + ","
            + "\"enabledForGroupAccessLevels\":[\"NO_ACCESS\"]" + ","
            + "\"enabledForProjectAccessLevels\":[\"NO_ACCESS\"]" + "," + "\"name\":\"x\"" + ","
            + "\"requirements\":[\"APPLY_SECURITY_SCAN_PROFILES\"]" + "," + "\"value\":\"APPLY_SECURITY_SCAN_PROFILES\""
            + "}";

    private static List<Object> readWithArguments(final GitLabCustomizableStandardPermissionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.availableFor());
        values.add(selector.description());
        values.add(selector.enabledForGroupAccessLevels());
        values.add(selector.enabledForProjectAccessLevels());
        values.add(selector.name());
        values.add(selector.requirements());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomizableStandardPermissionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomizableStandardPermissionSelectorImpl::new,
                GitLabCustomizableStandardPermissionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        "x",
                        List.of(GitLabAccessLevelEnum.NO_ACCESS),
                        List.of(GitLabAccessLevelEnum.NO_ACCESS),
                        "x",
                        List.of(GitLabMemberRoleStandardPermission.APPLY_SECURITY_SCAN_PROFILES),
                        GitLabMemberRoleStandardPermission.APPLY_SECURITY_SCAN_PROFILES);
    }
}

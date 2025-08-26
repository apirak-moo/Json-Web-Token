<template>
    <div>
        <form @submit="OnSubmit">
            <Card>
                <CardHeader>
                    <CardTitle>ฟอร์มลงเบียน</CardTitle>
                    <CardDescription>กรอกข้อมูลลงเบียนให้ครบ</CardDescription>
                </CardHeader>
                <CardContent class="flex flex-col gap-5">

                    <FormField v-slot="{ componentField }" name="email">
                        <FormItem>
                            <FormLabel>อีเมลล์</FormLabel>
                            <FormControl>
                                <Input type="email" placeholder="กรอกอีเมลล์" v-bind="componentField" />
                            </FormControl>
                            <FormDescription />
                            <FormMessage />
                        </FormItem>
                    </FormField>

                    <FormField v-slot="{ componentField }" name="password">
                        <FormItem>
                            <FormLabel>รหัสผ่าน</FormLabel>
                            <FormControl>
                                <Input type="password" placeholder="กรอกรหัสผ่าน" v-bind="componentField" />
                            </FormControl>
                            <FormDescription />
                            <FormMessage />
                        </FormItem>
                    </FormField>

                    <FormField v-slot="{ componentField }" name="password_confirm">
                        <FormItem>
                            <FormLabel>ยืนยันรหัสผ่าน</FormLabel>
                            <FormControl>
                                <Input type="password" placeholder="กรอกรหัสผ่าน" v-bind="componentField" />
                            </FormControl>
                            <FormDescription />
                            <FormMessage />
                        </FormItem>
                    </FormField>

                </CardContent>
                <CardFooter>
                    <Button class="w-full cursor-pointer" type="submit">
                        ลงทะเบียน
                    </Button>
                </CardFooter>
            </Card>
        </form>
    </div>
</template>

<script lang="ts" setup>

import {
    Card,
    CardContent,
    CardDescription,
    CardFooter,
    CardHeader,
    CardTitle,
} from '@/components/ui/card'
import {
    FormControl,
    FormDescription,
    FormField,
    FormItem,
    FormLabel,
    FormMessage
} from '@/components/ui/form'
import { Input } from '@/components/ui/input'
import Button from './ui/button/Button.vue';
import { toTypedSchema } from '@vee-validate/zod';
import z from 'zod/v4';
import { useForm } from 'vee-validate';
import type { RegisterForm } from '@/types/interface';

const formSchema = toTypedSchema(
    z.object({
        email: z.string()
            .email({ message: "กรุณากรอกอีเมลที่ถูกต้อง" })
            .regex(z.regexes.html5Email, { message: "รูปแบบอีเมลไม่ถูกต้อง" }),
        password: z.string()
            .min(1, { message: "กรุณากรอกรหัสผ่าน" })
            .max(100, { message: "รหัสผ่านต้องไม่เกิน 100 ตัวอักษร" }),
        password_confirm: z.string()
            .min(1, { message: "กรุณากรอกรหัสผ่าน" })
            .max(100, { message: "รหัสผ่านต้องไม่เกิน 100 ตัวอักษร" }),
    }).refine((data) => data.password === data.password_confirm, {
        message: "รหัสผ่านไม่ตรงกัน",
        path: ["password_confirm"]
    })
);

const { handleSubmit } = useForm({
    validationSchema: formSchema,
    initialValues: {
        email: "",
        password: "",
        password_confirm: ""
    }
})

const OnSubmit = handleSubmit((values) => {
    const response: RegisterForm = {
        email: values.email,
        password: values.password
    }
    console.log(response)
})

</script>

<style></style>